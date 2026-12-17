package irvine.oeis.a331;

import irvine.oeis.a147.A147636;

/**
 * A331475 a(n) is the smallest n-digit number using each digit 0 to n-1 once, such that the numbers formed by its last k digits are divisible by k, (k = 1..n).
 * @author Georg Fischer
 */
public class A331475 extends A147636 {

  /** Construct the sequence. */
  public A331475() {
    super(false, true);
  }
}
