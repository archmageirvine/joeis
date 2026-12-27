package irvine.oeis.a147;

import irvine.oeis.a029.A029722;
import irvine.util.string.French;

/**
 * A147876 Smallest nonnegative integer containing the n-th letter of the alphabet (in French), or -1 if no such number exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A147876 extends A029722 {

  /** Construct the sequence. */
  public A147876() {
    super(n -> French.SINGLETON.toText(n).replace('\u00e9', 'e'), 0, ALPHABET, "mille", "million", "milliard", "billion");
  }
}
