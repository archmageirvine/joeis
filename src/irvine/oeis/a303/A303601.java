package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303601 Number of ways to write n as a*(a+1)/2 + b*(b+1)/2 + Bell(k) + Bell(m) with 0 &lt;= a &lt;= b and 0 &lt; k &lt;= m, where Bell(k) denotes the k-th Bell number A000110(k).
 * @author Gregory Morse
 */
public class A303601 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303601() {
    super(1, k -> k.multiply(k.add(1)).divide(2), k -> Functions.BELL.z(k.add(1)));
  }
}
