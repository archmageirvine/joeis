package irvine.oeis.a032;

/**
 * A032043 "BFK" (reversible, size, unlabeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032043 extends A032005 {

  /** Construct the sequence. */
  public A032043() {
    super(Order.REVERSIBLE, k -> 2);
  }
}
