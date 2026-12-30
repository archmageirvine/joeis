package irvine.oeis.a039;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002212;
import irvine.oeis.a044.A044045;

/**
 * A039629 Mono-3-catahelicenes.
 * @author Gregory Morse
 */
public class A039629 extends AbstractSequence {

  protected enum Symmetry {
    ASYMMETRIC, SYMMETRIC, ALL
  }

  private final int mQ;
  private final Symmetry mSymmetry;
  private final Sequence mOriented = new A002212().skip(4);
  private final Sequence mFree = new A044045().skip(4);
  private int mN = 4;

  protected A039629(final int q, final Symmetry symmetry) {
    super(5);
    mQ = q;
    mSymmetry = symmetry;
  }

  /** Construct the sequence. */
  public A039629() {
    this(3, Symmetry.ASYMMETRIC);
  }

  @Override
  public Z next() {
    // Remove the trees embeddable on the cone from all rooted
    // appendages. A mirror pair contributes two oriented trees.
    final A039625.Census planar = new A039625.Census(++mN, mQ, true);
    final Z oriented = mOriented.next().subtract(planar.count());
    final Z free = mFree.next().subtract(planar.count().add(planar.fixed()).divide2());
    switch (mSymmetry) {
      case ASYMMETRIC:
        return oriented.subtract(free);
      case SYMMETRIC:
        return free.multiply2().subtract(oriented);
      default:
        return free;
    }
  }
}
