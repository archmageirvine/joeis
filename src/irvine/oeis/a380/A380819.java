package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A380819 Triangle read by rows where row n lists "weak" divisors d | n (i.e., d in A052485) such that rad(d)^2 does not divide d, where rad = A007947.
 * @author Gregory Morse
 */
public class A380819 extends DivisorRows {

  /** Construct the sequence. */
  public A380819() {
    super(2, 2, n -> filter(divisors(n), d -> !d.mod(Functions.RAD.z(d).square()).isZero()));
  }
}
