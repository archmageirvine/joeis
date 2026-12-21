package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A176847 The odd non-semiprime numbers.
 * @author Gregory Morse
 */
public class A176847 extends FilterSequence {

  /** Construct the sequence. */
  public A176847() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> (!Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2))) && n.isOdd());
  }
}
