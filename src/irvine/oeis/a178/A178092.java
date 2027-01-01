package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A178092 Lesser of emirp pairs whose digital sums are also emirps (A178091).
 * @author Gregory Morse
 */
public class A178092 extends FilterSequence {

  /** Construct the sequence. */
  public A178092() {
    super(1, new A178091(), n -> n.compareTo(Functions.REVERSE.z(n)) < 0);
  }
}
