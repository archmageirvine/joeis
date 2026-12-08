package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256345 Moduli n for which A248218(n) = 5 (length of the terminating cycle of 0 under x -&gt; x^2+1 modulo n).
 * @author Gregory Morse
 */
public class A256345 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256345() {
    super(1, 1, new A248218(), Z.valueOf(5));
  }
}
