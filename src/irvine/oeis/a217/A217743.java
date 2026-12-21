package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A217743 Excess of number of odds in the form 4k+1 over number of odds in the form 4k+3 in Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A217743 extends CollatzStatistic {

  /** Construct the sequence. */
  public A217743() {
    super(orbit -> Z.valueOf(orbit.stream().filter(Z::isOdd).mapToLong(x -> x.mod(4) == 1 ? 1 : -1).sum()));
  }
}
