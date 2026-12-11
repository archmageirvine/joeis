package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242266 a(n) = |{0 &lt; g &lt; prime(n): g is a primitive root mod prime(n) with g = sum_{j=1..k} prime(j) for some k &gt; 0}|.
 * @author Gregory Morse
 */
public class A242266 extends LambdaSequence {

  /** Construct the sequence. */
  public A242266() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.PRIME_PREFIX, false)));
  }
}
