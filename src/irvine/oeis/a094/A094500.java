package irvine.oeis.a094;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094500 Least number k such that (n+1)^k / n^k &gt;= 2.
 * @author Gregory Morse
 */
public class A094500 extends LambdaSequence {

  /** Construct the sequence. */
  public A094500() {
    super(1, n -> n == 1 ? Z.ONE : CR.LOG2.divide(CR.valueOf(n).inverse().add(1).log()).ceil());
  }
}
