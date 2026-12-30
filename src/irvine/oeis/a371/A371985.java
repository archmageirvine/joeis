package irvine.oeis.a371;

import irvine.oeis.a269.A269838;

/**
 * A371985 For n a power of 2, a(n) = n. Otherwise a(n) is the smallest novel multiple of a(n - 2^m), where 2^m is the greatest power of 2 not exceeding n.
 * @author Gregory Morse
 */
public class A371985 extends A269838 {

  /** Construct the sequence. */
  public A371985() {
    super(true);
  }
}
