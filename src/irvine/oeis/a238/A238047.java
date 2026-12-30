package irvine.oeis.a238;

import irvine.oeis.a233.A233184;
import irvine.util.string.Spanish;

/**
 * A238047 a(n) is the least number larger than the total number of letters in the Spanish names for all terms up to and including a(n).
 * @author Gregory Morse
 */
public class A238047 extends A233184 {

  /** Construct the sequence. */
  public A238047() {
    // The published examples include spaces, e.g. "cuarenta y ocho" contributes 15.
    super(Spanish.SINGLETON::toText, true);
  }
}
