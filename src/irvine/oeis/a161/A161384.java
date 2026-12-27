package irvine.oeis.a161;

import irvine.oeis.a036.A036747;
import irvine.util.string.Spanish;

/**
 * A161384 The numbers 0-100 in Spanish lexicographic order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A161384 extends A036747 {

  /** Construct the sequence. */
  public A161384() {
    super(1, n -> Spanish.SINGLETON.toText(n).replace('\u00E9', 'e').replace('\u00F3', 'o'));
  }
}
