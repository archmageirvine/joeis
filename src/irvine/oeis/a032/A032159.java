package irvine.oeis.a032;

/**
 * A032159 "CGK" (necklace, element, unlabeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032159 extends A032156 {

  @Override
  protected long colors(final int k) {
    return 2L * k - 1;
  }
}
