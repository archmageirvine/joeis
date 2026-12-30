package irvine.oeis.a233;

import irvine.util.string.German;

/**
 * A233188 a(n) is the least number not smaller than the total number of letters in the German names for all terms up to and including a(n).
 * @author Gregory Morse
 */
public class A233188 extends A233184 {

  /** Construct the sequence. */
  public A233188() {
    super(German.SINGLETON::toRawText, false);
  }
}
