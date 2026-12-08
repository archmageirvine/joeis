package irvine.oeis.a362;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A362666 a(n) is the largest m such that iphi(m) = n, where iphi is the infinitary totient function A091732, or a(n) = 0 if no such m exists.
 * a(n) = 0 if no such m exists.
 * @author Gregory Morse
 */
public class A362666 extends AbstractSequence {

  /** Construct the sequence. */
  public A362666() {
    super(1);
  }

  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    mN = mN.add(1);
    final List<Z> row = A362484.preimages(mN);
    return row.isEmpty() ? Z.ZERO : row.get(row.size() - 1);
  }
}
