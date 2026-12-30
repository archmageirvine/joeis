package irvine.oeis.a243;

/**
 * A243346 a(1) = 1, a(2n) = A005117(1+a(n)), a(2n+1) = A013929(a(n)), where A005117 are squarefree and A013929 are nonsquarefree numbers.
 * @author Gregory Morse
 */
public class A243346 extends A243344 {

  /** Construct the sequence. */
  public A243346() {
    super(true);
  }
}
