package irvine.oeis.a357;

import irvine.math.z.Z;

/**
 * A357992 a(1)=1,a(2)=2,a(3)=3. Thereafter, if there are prime divisors p of a(n-2) which do not divide a(n-1), a(n) is the least novel multiple of any such p. Otherwise a(n) is the least novel multiple of the squarefree kernel of a(n-2).
 * @author Gregory Morse
 */
public class A357992 extends A357963 {

  /** Construct the sequence. */
  public A357992() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return choose(i, j);
  }
}
