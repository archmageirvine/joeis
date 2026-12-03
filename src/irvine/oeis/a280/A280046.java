package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.MorphismTransform;

/**
 * A280046 Image of A053838 under the morphism 0 -&gt; 0000, 1 -&gt; 0100, 2 -&gt; 0110.
 * @author Gregory Morse
 */
public class A280046 extends MorphismTransform {

  /** Construct the sequence. */
  public A280046() {
    super(0, new LambdaSequence(0, n -> Functions.DIGIT_SUM.z(3, n).mod(Z.THREE)), "0->0000,1->0100,2->0110");
  }
}
