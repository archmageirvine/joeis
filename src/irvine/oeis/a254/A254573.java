package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A254573 Number of ways to write n = x*(x+1) + y*(3*y+1)/2 + z*(3*z-1)/2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A254573 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A254573() {
    super(0,
      k -> k.multiply(k.add(1)),
      k -> k.multiply(k.multiply(3).add(1)).divide2(),
      Functions.PENTAGONAL::z);
  }
}
