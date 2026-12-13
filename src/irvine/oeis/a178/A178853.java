package irvine.oeis.a178;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178853 "Josephus problem": n persons stand in a circle and eliminate every seventh person counting clockwise until only person a(n) is remaining.
 * @author Gregory Morse
 */
public class A178853 extends LambdaSequence {

  /** Construct the sequence. */
  public A178853() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> 7)));
  }
}
