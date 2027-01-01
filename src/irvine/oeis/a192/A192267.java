package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A192267 Anti-deficient numbers.
 * @author Gregory Morse
 */
public class A192267 extends FilterSequence {

  /** Construct the sequence. */
  public A192267() {
    super(1, new A000027(), n -> Functions.ANTISIGMA1.z(n).compareTo(n) < 0);
  }
}
