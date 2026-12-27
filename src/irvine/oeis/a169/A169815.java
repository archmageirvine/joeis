package irvine.oeis.a169;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A169815 a(n) = lcm(1, 2, ..., n)^(n-1)/(n!*(n-1)!).
 * @author Gregory Morse
 */
public class A169815 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A169815() {
    super(1, new A003418().skip(1), (n, v) -> v.pow(n - 1).divide(Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(n - 1))));
  }
}
