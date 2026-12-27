package irvine.oeis.a208;

import irvine.oeis.a029.A029722;
import irvine.util.string.German;

/**
 * A208934 Smallest positive integer containing the n-th letter of the alphabet in German, including the umlauts and \u00df (sharp s), but treating the letters a, o, u separately from their umlauted versions, or -1 if no such integer exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A208934 extends A029722 {

  /** Construct the sequence. */
  public A208934() {
    super(German.SINGLETON::toText, 1, ALPHABET + "\u00e4\u00f6\u00fc\u00df", "tausend", "million", "milliarde", "billion", "billiarde", "trillion", "trilliarde", "quadrillion", "quadrilliarde", "quintillion", "quintilliarde", "sextillion", "sextilliarde", "septillion", "septilliarde", "oktillion");
  }
}
