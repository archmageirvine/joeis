package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A192268 Anti-abundant numbers.
 * @author Gregory Morse
 */
public class A192268 extends FilterSequence {

  /** Construct the sequence. */
  public A192268() {
    super(1, new A000027(), n -> Functions.ANTISIGMA1.z(n).compareTo(n) > 0);
  }
}
