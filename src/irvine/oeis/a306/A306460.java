package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306460 Number of ways to write n as x*(2x-1) + y*(y+1)/2 + z*(z+1)*(z+2)/6, where x,y,z are nonnegative integers with x &gt; 0.
 * @author Gregory Morse
 */
public class A306460 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306460() {
    super(1,
      k -> Functions.HEXAGONAL.z(k.add(1)),
      Functions.TRIANGULAR::z,
      k -> Binomial.binomial(k.add(2), 3));
  }
}
