package irvine.oeis.a343;

import irvine.oeis.SumRepresentationSequence;

/**
 * A343391 Number of ways to write n as x^2 + [y^2/4] + [z^4/6] with x,y,z positive integers, where [.] is the floor function.
 * @author Gregory Morse
 */
public class A343391 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343391() {
    super(1,
      k -> k.add(1).square(),
      k -> k.add(1).square().divide(4),
      k -> k.add(1).pow(4).divide(6));
  }
}
