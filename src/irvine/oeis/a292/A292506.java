package irvine.oeis.a292;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a027.A027306;

/**
 * A292506 Number T(n,k) of multisets of exactly k nonempty binary words with a total of n letters such that no word has a majority of 0's; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A292506 extends MultisetComponents {

  /** Construct the sequence. */
  public A292506() {
    super(0, new A027306().skip(1));
  }
}
