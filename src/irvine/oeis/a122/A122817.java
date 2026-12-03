package irvine.oeis.a122;

/**
 * A122817 Terms in A122376 that differ from corresponding term in A122811.
 * @author Gregory Morse
 */
public class A122817 extends DivisorSignatureComparison {

  /** Construct the sequence. */
  public A122817() {
    super(new A122376(), new A122811());
  }
}
