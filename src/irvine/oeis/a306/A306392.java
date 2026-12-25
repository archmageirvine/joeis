package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a000.A000079;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306392 a(n) = 2^n with 1's and 2's swapped.
 * @author Gregory Morse
 */
public class A306392 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306392() {
    super(0, new A000079(), k -> new Z(k.toString().replace('1', 'a').replace('2', '1').replace('a', '2')));
  }
}
