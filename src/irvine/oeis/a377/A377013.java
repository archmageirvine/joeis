package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A377013 a(n) = floor(n!*(e - 1/24)).
 * @author Gregory Morse
 */
public class A377013 extends LambdaSequence {

  /** Construct the sequence. */
  public A377013() {
    super(0, n -> CR.E.subtract(CR.ONE.divide(24)).multiply(Functions.FACTORIAL.z(n)).floor());
  }
}
