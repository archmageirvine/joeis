package irvine.oeis.a176;

/**
 * A176468 A symmetrical triangle:q=3;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=A060187(n,m)-c(n,q)/(c(m,q)*c(n-m,q))+1.
 * @author Gregory Morse
 */
public class A176468 extends A176467 {

  /** Construct the sequence. */
  public A176468() {
    super(3);
  }
}
