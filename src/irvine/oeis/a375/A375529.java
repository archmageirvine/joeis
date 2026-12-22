package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375529 Lexicographically earliest sequence of positive integers a(1), a(2), a(3), ... such that for any n &gt; 0, Sum_{k = 1..n} prime(k)/a(k) &lt; 1.
 * @author Gregory Morse
 */
public class A375529 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375529() {
    super(1, new A375530(), (n, v) -> Functions.PRIME.z(n).multiply(v).add(1));
  }
}
