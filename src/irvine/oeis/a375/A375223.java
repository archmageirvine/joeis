package irvine.oeis.a375;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000680;
import irvine.oeis.a374.A374980;

/**
 * A375223 a(n) is the number of permutations of the multiset 1,1, 2,2, ..., n,n such that at least one pair k,k stays at its initial locations 2k-1, 2k.
 * @author Gregory Morse
 */
public class A375223 extends Combiner {

  /** Construct the sequence. */
  public A375223() {
    super(1, new A000680().skip(), new A374980().skip(), SUBTRACT);
  }
}
