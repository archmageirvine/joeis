package irvine.oeis.a326;

import irvine.oeis.Combiner;
import irvine.oeis.a006.A006128;

/**
 * A326981 Total number of composite parts in all partitions of n.
 * @author Gregory Morse
 */
public class A326981 extends Combiner {

  /** Construct the sequence. */
  public A326981() {
    super(0, new A006128(), new A326957(), SUBTRACT);
  }
}
