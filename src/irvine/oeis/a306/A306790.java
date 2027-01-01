package irvine.oeis.a306;

import irvine.math.z.Binomial;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A306790 Number of ways to write n as x*(3*x+1)/2 + y*(y+1)*(y+2)/2 + z*(z+1)*(z+2)/6, where x is a nonzero integer, and y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A306790 extends SumRepresentationSequence {

  private static final A001318 PENTAGONAL = new A001318();

  /** Construct the sequence. */
  public A306790() {
    super(1,
      k -> PENTAGONAL.a(k.add(1)),
      k -> Binomial.binomial(k.add(2), 3).multiply(3),
      k -> Binomial.binomial(k.add(2), 3));
  }
}
