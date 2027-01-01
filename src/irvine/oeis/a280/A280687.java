package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280687 a(n) = n / A280686(n); n divided by its largest Fibonacci proper divisor, a(1) = 1.
 * @author Gregory Morse
 */
public class A280687 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280687() {
    super(1, new A280686(), (k, n) -> Z.valueOf(k).divide(n));
  }
}
