package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a070.A070168;

/**
 * A285098 Row sums of irregular triangle A070168.
 * @author Gregory Morse
 */
public class A285098 extends Sequence1 {

  private final A070168 mSeq = new A070168();

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    Z term;
    do {
      term = mSeq.next();
      sum = sum.add(term);
    } while (!term.isOne());
    return sum;
  }
}
