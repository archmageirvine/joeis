package irvine.oeis.a321;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321991 a(n) = round(1/frac(log(n!))) for n &gt; 1; a(0) = a(1) = 0.
 * @author Gregory Morse
 */
public class A321991 extends LambdaSequence {

  /** Construct the sequence. */
  public A321991() {
    super(0, n -> n < 2 ? Z.ZERO : CR.valueOf(Functions.FACTORIAL.z(n)).log().frac().inverse().round());
  }
}
