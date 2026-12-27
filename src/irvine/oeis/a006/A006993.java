package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A006993 n! in base n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A006993 extends FiniteSequence {

  /** Construct the sequence. */
  public A006993() {
    super(1, FINITE, Z.ONE);
    for (int n = 2; n <= 10; ++n) {
      add(new Z(Functions.FACTORIAL.z(n).toString(n)));
    }
  }
}
