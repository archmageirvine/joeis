package irvine.oeis.a273;

import irvine.math.z.Z;

/**
 * A273957 G.f. A(x) satisfies: A(x - x/(1+x)*A(x)) = x.
 * @author Gregory Morse
 */
public class A273957 extends A273956 {

  /** Construct the sequence. */
  public A273957() {
    super(Z.ONE);
  }
}
