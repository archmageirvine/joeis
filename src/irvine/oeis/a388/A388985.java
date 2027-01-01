package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388985 Numbers k such that {sum of unitary divisors of k} plus {sum of squarefree divisors of k} does not exceed 2*k.
 * @author Gregory Morse
 */
public class A388985 extends FilterSequence {

  /** Construct the sequence. */
  public A388985() {
    super(1, new A000027(), k -> Functions.USIGMA1.z(k).add(Functions.SIGMA1.z(Functions.RAD.z(k))).compareTo(k.multiply2()) <= 0);
  }
}
