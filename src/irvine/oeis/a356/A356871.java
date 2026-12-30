package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A356871 Primitive coreful abundant numbers (second definition): coreful abundant numbers (A308053) that are powerful numbers (A001694).
 * @author Gregory Morse
 */
public class A356871 extends FilterSequence {

  /** Construct the sequence. */
  public A356871() {
    super(1, new A001694(), n -> Predicates.ABUNDANT.is(n.divide(Functions.RAD.z(n))));
  }
}
