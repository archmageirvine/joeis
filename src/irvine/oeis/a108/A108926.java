package irvine.oeis.a108;

import irvine.oeis.DivisorSumFilter;

/**
 * A108926 Initial members of abundant quintuplets, i.e., values of k such that (k, k+2, k+4, k+6, k+8) are all abundant numbers.
 * @author Gregory Morse
 */
public class A108926 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A108926() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    for (int i = 0; i < 10; i += 2) {
      if (sigma(i) <= 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
