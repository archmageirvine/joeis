package irvine.oeis.a352;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352264 Integers that need 6 iterations of the map x-&gt;A352172(x) to reach 1.
 * @author Gregory Morse
 */
public class A352264 extends FilterSequence {

  /** Construct the sequence. */
  public A352264() {
    super(1, new A000027(), n -> A352172.reachesOne(n, 6));
  }
}
