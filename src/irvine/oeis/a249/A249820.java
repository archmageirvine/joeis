package irvine.oeis.a249;

/**
 * A249820 a(1) = 0 and for n &gt; 1: a(n) = A249810(n) - A078898(n) = A078898(A003961(n)) - A078898(n).
 * @author Gregory Morse
 */
public class A249820 extends A249810 {

  /** Construct the sequence. */
  public A249820() {
    super(true);
  }
}
