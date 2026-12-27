package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A380672 Triangle read by rows where row n lists divisors d | n such that rad(d) != rad(n), where rad = A007947.
 * @author Gregory Morse
 */
public class A380672 extends DivisorRows {

  /** Construct the sequence. */
  public A380672() {
    super(2, 2, n -> filter(divisors(n), d -> !Functions.RAD.z(d).equals(Functions.RAD.z(n))));
  }
}
