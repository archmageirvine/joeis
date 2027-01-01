package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.a114.A114537;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A370094 Rectangular array read by antidiagonals: A(n,k) = prime(A114537(n,k)).
 * @author Gregory Morse
 */
public class A370094 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A370094() {
    super(1, new A114537(), Functions.PRIME::z);
  }
}
