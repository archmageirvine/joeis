package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.InvertTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230253 Coefficients of power series A(x) such that coefficient of x^n in A(x)^(n+1) equals (n+1)*(n+2)!/2 for n&gt;=0.
 * @author Gregory Morse
 */
public class A230253 extends InvertTransform {

  /** Construct the sequence. */
  public A230253() {
    super(0, new SimpleTransformSequence(new SeriesReversionSequence(0, new LambdaSequence(k -> Functions.FACTORIAL.z(k + 2).divide2())), Z::negate));
  }
}
