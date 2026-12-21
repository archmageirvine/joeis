package irvine.oeis.a176;

/**
 * A176469 A symmetrical triangle:q=4;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=A060187(n,m)-c(n,q)/(c(m,q)*c(n-m,q))+1.
 * @author Gregory Morse
 */
public class A176469 extends A176467 {

  /** Construct the sequence. */
  public A176469() {
    super(4);
  }
}
