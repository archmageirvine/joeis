package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A178093 Larger of emirp pairs whose digital sums are also emirps (A178091).
 * @author Gregory Morse
 */
public class A178093 extends FilterSequence {

  /** Construct the sequence. */
  public A178093() {
    super(1, new A178091(), n -> n.compareTo(Functions.REVERSE.z(n)) > 0);
  }
}
