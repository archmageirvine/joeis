package irvine.oeis.a382;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003714;

/**
 * A382631 Integers whose binary representation contains exactly four 1's, no two 1's being adjacent.
 * @author Gregory Morse
 */
public class A382631 extends FilterSequence {

  /** Construct the sequence. */
  public A382631() {
    super(1, new A003714(), n -> n.bitCount() == 4);
  }
}
