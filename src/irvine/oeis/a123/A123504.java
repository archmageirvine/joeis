package irvine.oeis.a123;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A123504 Sequence generated from the first nontrivial zero of the Riemann zeta function.
 * @author Gregory Morse
 */
public class A123504 extends AbstractSequence {

  private final CR mT;
  private long mN = 1;

  protected A123504(final int index) {
    super(2);
    mT = new ZetaZero(index);
  }

  /** Construct the sequence. */
  public A123504() {
    this(1);
  }

  @Override
  public Z next() {
    return CR.valueOf(++mN).log().multiply(mT).sin().signum() < 0 ? Z.ONE : Z.ZERO;
  }
}
