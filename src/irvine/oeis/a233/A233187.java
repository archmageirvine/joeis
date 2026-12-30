package irvine.oeis.a233;

import irvine.util.string.German;

/**
 * A233187 a(n) is the least number larger than the total number of letters in the German names for all terms up to and including a(n).
 * @author Gregory Morse
 */
public class A233187 extends A233184 {

  /** Construct the sequence. */
  public A233187() {
    super(German.SINGLETON::toRawText, true);
  }
}
