package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.SumRepresentationSequence;

/**
 * A275150 Number of ordered ways to write n as x^3 + 2*y^2 + k*z^2, where x,y,z are nonnegative integers, k is 1 or 5, and k = 1 if z = 0.
 * @author Gregory Morse
 */
public class A275150 extends Combiner {

  /** Construct the sequence. */
  public A275150() {
    super(0, new SumRepresentationSequence(0, k -> k.pow(3), k -> k.square().multiply2(), Z::square),
      new SumRepresentationSequence(0, k -> k.pow(3), k -> k.square().multiply2(), k -> k.add(1).square().multiply(5)), ADD);
  }
}
