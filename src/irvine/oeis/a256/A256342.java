package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256342 Moduli n for which A248218(n) = 2 (length of the terminating cycle of 0 under x -&gt; x^2+1 modulo n).
 * @author Gregory Morse
 */
public class A256342 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256342() {
    super(1, 1, new A248218(), Z.valueOf(2));
  }
}
