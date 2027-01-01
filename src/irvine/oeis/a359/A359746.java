package irvine.oeis.a359;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.oeis.FilterSequence;

/**
 * A359746 Numbers k such that k, k+1 and k+2 have the same ordered prime signature.
 * @author Gregory Morse
 */
public class A359746 extends FilterSequence {

  /** Construct the sequence. */
  public A359746() {
    super(1, new A359745(), n -> Arrays.equals(FactorUtils.primeSignature(n), FactorUtils.primeSignature(n.add(2))));
  }
}
