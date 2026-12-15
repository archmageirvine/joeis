package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A215980 Number of simple unlabeled graphs on n nodes with exactly 10 connected components that are trees or cycles.
 * @author Gregory Morse
 */
public class A215980 extends AbstractSequence {

  private final A215977 mT = new A215977();
  private int mN;

  protected A215980(final int k) {
    super(k);
    mN = k - 1;
  }

  /** Construct the sequence. */
  public A215980() {
    this(10);
  }

  @Override
  public Z next() {
    return mT.count(++mN, getOffset());
  }
}
