package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256343 Moduli k for which A248218(k) = 3 (length of the terminating cycle of 0 under x -&gt; x^2+1 modulo k).
 * @author Gregory Morse
 */
public class A256343 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256343() {
    super(1, 1, new A248218(), Z.valueOf(3));
  }
}
