package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333244 Prime numbers with prime indices in A333243.
 * @author Gregory Morse
 */
public class A333244 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333244() {
    super(1, new A333243(), v -> Functions.PRIME.z(v));
  }
}
