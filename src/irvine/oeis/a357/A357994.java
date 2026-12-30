package irvine.oeis.a357;

import irvine.math.z.Z;

/**
 * A357994 a(1)=1, a(2)=2. Thereafter, if there are prime divisors p of a(n-1) which do not divide a(n-2), a(n) is the greatest least multiple of any such p which has not already occurred. Otherwise a(n) is the least novel multiple of the squarefree kernel of a(n-1). (see comments).
 * @author Gregory Morse
 */
public class A357994 extends A357963 {

  @Override
  protected Z better(final Z a, final Z b) {
    return a.max(b);
  }
}
